package com.example;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class StringProcessorTest {
    @Test
    public void testDeleteStrategy() {
        ReplacementStrategy strategy = new DeleteStrategy();
        assertEquals("d", StringProcessor.process("aabccccbbad", strategy));
        assertEquals("", StringProcessor.process("aabccccbbadddd", strategy));
        assertEquals("bccbbad", StringProcessor.process("aaabccbbad", strategy));
        assertEquals("abccbba", StringProcessor.process("abccbbadddd", strategy));
        assertEquals("ab", StringProcessor.process("ab", strategy));
    }

    @Test
    public void testFrontCharStrategy() {
        FrontCharStrategy strategy = new FrontCharStrategy();
        assertEquals("d", StringProcessor.process("aabccccbbad", strategy));
        assertEquals("", StringProcessor.process("aabccccbbadddd", strategy));
        assertEquals("bccbbad", StringProcessor.process("aaabccbbad", strategy));
        assertEquals("abccbbaa", StringProcessor.process("abccbbadddd", strategy));
        assertEquals("ab", StringProcessor.process("ab", strategy));
    }

    @Test
    public void testNullInput() {
        ReplacementStrategy frontCharStrategy = new FrontCharStrategy();
        assertThrows(IllegalArgumentException.class, () -> StringProcessor.process(null, frontCharStrategy));
        ReplacementStrategy deleteStrategy = new DeleteStrategy();
        assertThrows(IllegalArgumentException.class, () -> StringProcessor.process(null, deleteStrategy));
    }
}