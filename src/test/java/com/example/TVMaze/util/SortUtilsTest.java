package com.example.TVMaze.util;

import com.example.TVMaze.domain.Series;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SortUtilsTest {

    @Test
    public void testQuickSort() {
        List<Series> list = new ArrayList<>();

        Series s1 = new Series();
        s1.setId(1L);
        s1.setName("B Show");
        s1.setRating(8.0);
        Series s2 = new Series();
        s2.setId(2L);
        s2.setName("A Show");
        s2.setRating(8.0);
        Series s3 = new Series();
        s3.setId(3L);
        s3.setName("C Show");
        s3.setRating(9.0);

        list.add(s1);
        list.add(s2);
        list.add(s3);

        SortUtils.quickSort(list, 0, list.size() - 1);

        assertEquals(3L, list.get(0).getId());
        assertEquals(2L, list.get(1).getId());
        assertEquals(1L, list.get(2).getId());
    }
}
