package org.example.core.convert.support;

import org.example.core.convert.ConversionException;
import org.example.core.convert.converter.Converter;

/**
 * 将字符串转换为整数的转换器
 */
public class StringToIntegerConverter implements Converter<String, Integer> {
    
    @Override
    public Integer convert(String source) {
        if (source == null || source.isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(source.trim());
        }
        catch (NumberFormatException ex) {
            throw new ConversionException("Failed to convert String to Integer: " + ex.getMessage(), ex);
        }
    }
} 