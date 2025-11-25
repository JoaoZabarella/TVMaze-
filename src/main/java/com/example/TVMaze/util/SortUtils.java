package com.example.TVMaze.util;

import com.example.TVMaze.domain.Series;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortUtils {

    public static void quickSort(List<Series> list, int low, int high) {
        if (low < high) {
            int pi = partition(list, low, high);
            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }
    }

    private static int partition(List<Series> list, int low, int high) {
        Series pivot = list.get(high);
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (compare(list.get(j), pivot) <= 0) {
                i++;
                Collections.swap(list, i, j);
            }
        }
        Collections.swap(list, i + 1, high);
        return i + 1;
    }

    private static int compare(Series s1, Series s2) {

        double r1 = s1.getRating() != null ? s1.getRating() : 0.0;
        double r2 = s2.getRating() != null ? s2.getRating() : 0.0;
        if (r1 > r2)
            return -1;
        if (r1 < r2)
            return 1;

        int nameCompare = s1.getName().compareToIgnoreCase(s2.getName());
        if (nameCompare != 0)
            return nameCompare;

        return s1.getId().compareTo(s2.getId());
    }
}
