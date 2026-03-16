package helpers.directory.common;

public enum LocatorType {
        id,
        name,
        className,
        tagName,
        linkText,
        css,
        xpath;

        public static LocatorType fromString(String typeString) {
                if (typeString == null || typeString.isEmpty()) {
                        throw new IllegalArgumentException("Type string cannot be null or empty");
                }

                try {
                        return LocatorType.valueOf(typeString.trim());
                } catch (IllegalArgumentException e) {
                        throw new IllegalArgumentException(
                                "Unknown locator type: " + typeString +
                                        ". Supported types: " + java.util.Arrays.toString(LocatorType.values())
                        );
                }
        }
}
