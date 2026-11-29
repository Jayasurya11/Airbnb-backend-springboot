package com.example.backend.service;

import com.example.backend.model.Place;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Price-filtered place queries.
 * Filter semantics (unchanged from the Node version): a positive filter <= 100000 means
 * price <= filter; a filter above 100000 means price > filter; no/invalid filter means no price constraint.
 */
@Service
public class PlaceService {

    private static final double THRESHOLD = 100000;

    private final MongoTemplate mongo;

    public PlaceService(MongoTemplate mongo) {
        this.mongo = mongo;
    }

    /** Lenient parse that mirrors JS `filter > 0`: anything non-numeric or <= 0 is "no filter". */
    public static Double parseFilter(String raw) {
        if (raw == null || raw.isBlank()) return null;
        try {
            double v = Double.parseDouble(raw.trim());
            return v > 0 ? v : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public List<Place> findAll(Double filter) {
        return run(new ArrayList<>(), filter);
    }

    public List<Place> findByCategory(String category, Double filter) {
        List<Criteria> parts = new ArrayList<>();
        parts.add(Criteria.where("category").is(category));
        return run(parts, filter);
    }

    /** Matches city first, then state (skipped when q is "NA"), then country. */
    public List<Place> search(String q, Double filter) {
        Pattern p = Pattern.compile(Pattern.quote(q), Pattern.CASE_INSENSITIVE);

        List<Place> result = byField("city", p, filter);
        if (!result.isEmpty()) return result;

        if (!"NA".equals(q)) {
            result = byField("state", p, filter);
            if (!result.isEmpty()) return result;
        }
        return byField("country", p, filter);
    }

    private List<Place> byField(String field, Pattern p, Double filter) {
        List<Criteria> parts = new ArrayList<>();
        parts.add(Criteria.where(field).regex(p));
        return run(parts, filter);
    }

    private List<Place> run(List<Criteria> parts, Double filter) {
        if (filter != null) {
            parts.add(filter <= THRESHOLD
                    ? Criteria.where("price").lte(filter)
                    : Criteria.where("price").gt(filter));
        }
        Query query = parts.isEmpty()
                ? new Query()
                : new Query(new Criteria().andOperator(parts.toArray(new Criteria[0])));
        return mongo.find(query, Place.class);
    }
}
