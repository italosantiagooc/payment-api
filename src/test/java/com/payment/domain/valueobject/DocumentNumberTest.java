package com.payment.domain.valueobject;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("DocumentNumber Value Object Tests")
class DocumentNumberTest {

    @Test
    @DisplayName("Should create CPF with valid format")
    void shouldCreateCPF_WithValidFormat() {
        String cpf = "12345678901";

        DocumentNumber document = new DocumentNumber(cpf);

        assertNotNull(document);
        assertEquals("12345678901", document.getValue());
        assertTrue(document.isCPF());
        assertFalse(document.isCNPJ());
    }

    @Test
    @DisplayName("Should create CNPJ with valid format")
    void shouldCreateCNPJ_WithValidFormat() {
        String cnpj = "12345678000195";

        DocumentNumber document = new DocumentNumber(cnpj);

        assertNotNull(document);
        assertEquals("12345678000195", document.getValue());
        assertTrue(document.isCNPJ());
        assertFalse(document.isCPF());
    }

    @Test
    @DisplayName("Should remove non-numeric characters from document")
    void shouldRemoveNonNumeric_CharactersFromDocument() {
        String cpfWithFormatting = "123.456.789-01";

        DocumentNumber document = new DocumentNumber(cpfWithFormatting);

        assertEquals("12345678901", document.getValue());
        assertTrue(document.isCPF());
    }

    @Test
    @DisplayName("Should remove all non-numeric characters from CNPJ")
    void shouldRemoveAllNonNumeric_CharactersFromCNPJ() {
        String cnpjWithFormatting = "12.345.678/0001-95";

        DocumentNumber document = new DocumentNumber(cnpjWithFormatting);

        assertEquals("12345678000195", document.getValue());
        assertTrue(document.isCNPJ());
    }

    @Test
    @DisplayName("Should create document using factory method")
    void shouldCreateDocument_UsingFactoryMethod() {
        String cpf = "98765432100";

        DocumentNumber document = DocumentNumber.of(cpf);

        assertNotNull(document);
        assertEquals("98765432100", document.getValue());
        assertTrue(document.isCPF());
    }

    @Test
    @DisplayName("Should throw exception when document is null")
    void shouldThrowException_WhenDocumentIsNull() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new DocumentNumber(null)
        );
        assertEquals("Document number cannot be null or blank", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when document is blank")
    void shouldThrowException_WhenDocumentIsBlank() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new DocumentNumber("   ")
        );
        assertEquals("Document number cannot be null or blank", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when document is empty")
    void shouldThrowException_WhenDocumentIsEmpty() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new DocumentNumber("")
        );
        assertEquals("Document number cannot be null or blank", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when document has invalid length")
    void shouldThrowException_WhenDocumentHasInvalidLength() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new DocumentNumber("123456789")
        );
        assertEquals("Document must be CPF (11 digits) or CNPJ (14 digits)", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when document has too many digits")
    void shouldThrowException_WhenDocumentHasTooManyDigits() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new DocumentNumber("123456789012345")
        );
        assertEquals("Document must be CPF (11 digits) or CNPJ (14 digits)", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when document has exactly 10 digits")
    void shouldThrowException_WhenDocumentHasExactlyTenDigits() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new DocumentNumber("1234567890")
        );
        assertEquals("Document must be CPF (11 digits) or CNPJ (14 digits)", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when document has exactly 12 digits")
    void shouldThrowException_WhenDocumentHasExactlyTwelveDigits() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new DocumentNumber("123456789012")
        );
        assertEquals("Document must be CPF (11 digits) or CNPJ (14 digits)", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when document has exactly 13 digits")
    void shouldThrowException_WhenDocumentHasExactlyThirteenDigits() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new DocumentNumber("1234567890123")
        );
        assertEquals("Document must be CPF (11 digits) or CNPJ (14 digits)", exception.getMessage());
    }

    @Test
    @DisplayName("Should be equal when documents have same value")
    void shouldBeEqual_WhenDocumentsHaveSameValue() {
        DocumentNumber doc1 = new DocumentNumber("123.456.789-01");
        DocumentNumber doc2 = new DocumentNumber("12345678901");

        assertEquals(doc1, doc2);
        assertEquals(doc1.hashCode(), doc2.hashCode());
    }

    @Test
    @DisplayName("Should not be equal when documents have different values")
    void shouldNotBeEqual_WhenDocumentsHaveDifferentValues() {
        DocumentNumber doc1 = new DocumentNumber("12345678901");
        DocumentNumber doc2 = new DocumentNumber("98765432100");

        assertNotEquals(doc1, doc2);
    }

    @Test
    @DisplayName("Should not be equal to null")
    void shouldNotBeEqual_ToNull() {
        DocumentNumber document = new DocumentNumber("12345678901");

        assertNotEquals(document, null);
    }

    @Test
    @DisplayName("Should not be equal to different type")
    void shouldNotBeEqual_ToDifferentType() {
        DocumentNumber document = new DocumentNumber("12345678901");
        String string = "12345678901";

        assertNotEquals(document, string);
    }

    @Test
    @DisplayName("Should return correct string representation")
    void shouldReturnCorrect_StringRepresentation() {
        DocumentNumber document = new DocumentNumber("12345678901");

        String result = document.toString();

        assertEquals("12345678901", result);
    }

    @Test
    @DisplayName("Should handle document with mixed formatting")
    void shouldHandleDocument_WithMixedFormatting() {
        String cnpjWithMixedFormatting = "12.345.678/0001-95";

        DocumentNumber document = new DocumentNumber(cnpjWithMixedFormatting);

        assertEquals("12345678000195", document.getValue());
        assertTrue(document.isCNPJ());
    }

    @Test
    @DisplayName("Should handle document with only letters and symbols")
    void shouldHandleDocument_WithOnlyLettersAndSymbols() {
        String invalidDocument = "abc.def.ghi-jk";

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new DocumentNumber(invalidDocument)
        );
        assertEquals("Document must be CPF (11 digits) or CNPJ (14 digits)", exception.getMessage());
    }

    @Test
    @DisplayName("Should handle document with mixed numbers and letters")
    void shouldHandleDocument_WithMixedNumbersAndLetters() {
        String mixedDocument = "123abc456def789";

        assertThrows(IllegalArgumentException.class, () -> new DocumentNumber(mixedDocument));
    }
}
