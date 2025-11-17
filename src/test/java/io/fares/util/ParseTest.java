package io.fares.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import io.fares.message.exception.SystemException;

public class ParseTest {

    @ParameterizedTest
    @CsvSource({
        "0,  0",
        "123, 123",
        "-1,    -1",
        "１２３, 123"
    })
    public void parseStringToInt_数値の文字列から数値に変換される(String input, int expected) {
        int actual = Parse.parseStringToInt(input);

        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc"})
    public void parseStringToInt_数値以外の文字列ならばSystemExceptionをスロー(String input) {
        SystemException exception = assertThrows(SystemException.class,
                                    () -> Parse.parseStringToInt(input));

        assertEquals("数値を入力してください。", exception.getMessage());
    }

    @ParameterizedTest
    @CsvSource({
        "1.51, 1.51",
        "-2.5, -2.5",
        "3, 3",
        "-4, -4"
    })
    public void parseStringToDouble_小数の文字列から小数に変換される(String input, double expected){
        double actual = Parse.parseStringToDouble(input);

        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "１２３"})
    public void parseStringToDouble_小数以外の文字列ならばSystemExceptionをスロー(String input){
        SystemException exception = assertThrows(SystemException.class,
                                    () -> Parse.parseStringToDouble(input));
        
        assertEquals("数値を入力してください。", exception.getMessage());
    }
}
