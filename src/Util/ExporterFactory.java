package Util;

public class ExporterFactory {
    public static Exporter getExporter(String type) {
        if ("CSV".equalsIgnoreCase(type)) return new CSVExporter();
        if ("TXT".equalsIgnoreCase(type)) return new TXTExporter();
        throw new IllegalArgumentException("Unknown exporter: " + type);
    }
}