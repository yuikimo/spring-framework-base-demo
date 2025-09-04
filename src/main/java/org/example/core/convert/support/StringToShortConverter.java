package org.example.core.convert.support;

import org.example.core.convert.ConversionException;
import org.example.core.convert.converter.Converter;

/**
 * 将字符串转换为短整数的转换器
 */
public class StringToShortConverter implements Converter<String, Short> {
    
    @Override
    public Short convert(String source) {
        if (source == null || source.isEmpty()) {
            return null;
        }
        try {
            return Short.valueOf(source.trim());
        }
        catch (NumberFormatException ex) {
            throw new ConversionException("Failed to convert String to Short: " + ex.getMessage(), ex);
        }
    }
} 