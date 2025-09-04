package org.example.core.convert.support;

import org.example.core.convert.ConversionException;
import org.example.core.convert.converter.Converter;

/**
 * 将字符串转换为双精度浮点数的转换器
 */
public class StringToDoubleConverter implements Converter<String, Double> {
    
    @Override
    public Double convert(String source) {
        if (source == null || source.isEmpty()) {
            return null;
        }
        try {
            return Double.valueOf(source.trim());
        }
        catch (NumberFormatException ex) {
            throw new ConversionException("Failed to convert String to Double: " + ex.getMessage(), ex);
        }
    }
} 