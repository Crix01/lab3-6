package org.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class SpyTest {

    @Test
    void shouldSpyOnList() {
        List<String> realList = new ArrayList<>();

        List<String> spyList = spy(realList);

        spyList.add("Spring");
        spyList.add("Boot");

        verify(spyList).add("Spring");
        verify(spyList).add("Boot");

        assertEquals(2, spyList.size());

        when(spyList.size()).thenReturn(100);
        assertEquals(100, spyList.size());
    }
}