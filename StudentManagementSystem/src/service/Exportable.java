package service;

import java.util.List;

public interface Exportable<T> {
    void exportToCSV(List<T> list, String fileName);
    List<T> importFromCSV(String fileName);
}
