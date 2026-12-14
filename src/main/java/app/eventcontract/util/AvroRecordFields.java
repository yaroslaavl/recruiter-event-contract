package app.eventcontract.util;

import org.apache.avro.specific.SpecificRecord;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AvroRecordFields {

    private AvroRecordFields() {}

    public static Map<String, Object> fromAvroRecordtoMap(SpecificRecord record) {
        Map<String, Object> values = new LinkedHashMap<>();
        for (var field : record.getSchema().getFields()) {
            values.put(field.name(), record.get(field.pos()));
        }
        return values;
    }
}
