// © 2026 and later: Unicode, Inc. and others.
// License & terms of use: http://www.unicode.org/copyright.html
package com.ibm.icu.util;

/**
 * Exception thrown when an attempt is made to convert between units that are not compatible with
 * each other.
 *
 * <p>Examples of unit compatibility:
 *
 * <ul>
 *   <li>Converting {@code meter} to {@code mile} is linearly convertible (compatible).
 *   <li>Converting {@code liter-per-100-kilometer} to {@code mile-per-gallon} is reciprocally
 *       convertible (compatible).
 *   <li>Converting {@code meter} to {@code kilogram} is not convertible (incompatible).
 * </ul>
 *
 * @internal ICU 80 technology preview
 * @deprecated This API is for technology preview only.
 */
@Deprecated
public class UnitsIncompatibleException extends IllegalArgumentException {
    private static final long serialVersionUID = 1286569061095434541L;

    /**
     * Constructs a new {@code UnitsIncompatibleException} with no detail message.
     *
     * @internal ICU 80 technology preview
     * @deprecated This API is for technology preview only.
     */
    @Deprecated
    public UnitsIncompatibleException() {
        super();
    }

    /**
     * Constructs a new {@code UnitsIncompatibleException} with the specified detail message.
     *
     * @param message the detail message
     * @internal ICU 80 technology preview
     * @deprecated This API is for technology preview only.
     */
    @Deprecated
    public UnitsIncompatibleException(String message) {
        super(message);
    }

    /**
     * Constructs a new {@code UnitsIncompatibleException} with the specified cause.
     *
     * @param cause original exception
     * @internal ICU 80 technology preview
     * @deprecated This API is for technology preview only.
     */
    @Deprecated
    public UnitsIncompatibleException(Throwable cause) {
        super(cause);
    }

    /**
     * Constructs a new {@code UnitsIncompatibleException} with the specified detail message and
     * cause.
     *
     * @param message the detail message
     * @param cause original exception
     * @internal ICU 80 technology preview
     * @deprecated This API is for technology preview only.
     */
    @Deprecated
    public UnitsIncompatibleException(String message, Throwable cause) {
        super(message, cause);
    }
}
