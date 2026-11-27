package fi.solita.utils.query.backend.hibernate;

import static fi.solita.utils.functional.Collections.newArray;
import static fi.solita.utils.functional.FunctionalA.map;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

import org.hibernate.query.ResultListTransformer;
import org.hibernate.query.TupleTransformer;

import fi.solita.utils.functional.Pair;
import fi.solita.utils.functional.Tuple;

public final class TupleResultTransformer implements TupleTransformer<Object>, ResultListTransformer<Object> {
    private final String[] a;

    public TupleResultTransformer(String[] aliases) {
        this.a = aliases;
    }
    
    @Override
    public List<Object> transformList(List<Object> collection) {
        return collection;
    }

    @Override
    public Object transformTuple(Object[] tuple, String[] aliases) {
        if (aliases.length == 2) {
            List<String> aliasList = Arrays.asList(aliases);
            return Pair.of(tuple[aliasList.indexOf(a[0])], tuple[aliasList.indexOf(a[1])]);
        }
        return Tuple.of(transformArray(tuple, aliases));
    }

    Object[] transformArray(Object[] tuple, String[] aliases) {
        return newArray(Object.class, map(getter(Arrays.asList(aliases), tuple), a));
    }
    
    static final Function<String,Object> getter(final List<String> aliasList, final Object[] tuple) {
        return new Function<String,Object>() {
            @Override
            public Object apply(String source) {
                return tuple[aliasList.indexOf(source)];
            }
        };
    }
}