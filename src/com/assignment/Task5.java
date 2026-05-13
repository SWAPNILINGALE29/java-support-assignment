package com.assignment;

import java.util.List;

class Document {

    public String extractContent() {
        return "";
    }
}

class ValidationResult {

    public boolean isValid() {
        return true;
    }
}

public class Task5 {

    public ValidationResult validate(Document doc) {

        try {

            // FIX: Use IllegalArgumentException for expected validation failures
            if (doc == null) {
                throw new IllegalArgumentException("Document is null");
            }

            String content = doc.extractContent();

            // FIX: Handle null and empty content properly
            if (content == null || content.isEmpty()) {
                throw new IllegalArgumentException("Empty content");
            }

            return runValidationRules(content);

        } catch (IllegalArgumentException e) {

            // FIX: Avoid printStackTrace for expected validation failures
            System.out.println("Validation failed: " + e.getMessage());

            // FIX: Avoid returning null
            return new ValidationResult();

        } catch (Exception e) {

            System.out.println("Unexpected validation error");

            return new ValidationResult();
        }
    }

    public void validateBatch(List<Document> docs) {

        for (Document doc : docs) {

            try {

                ValidationResult r = validate(doc);

                // FIX: Prevent NullPointerException
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {

                // FIX: Do not silently swallow exceptions
                System.out.println("Batch validation failed");
            }
        }
    }

    private ValidationResult runValidationRules(String content) {

        return new ValidationResult();
    }

    private void saveResult(ValidationResult r) {

    }
}