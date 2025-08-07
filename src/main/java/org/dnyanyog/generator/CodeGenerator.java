package org.dnyanyog.generator;

import java.io.Serializable;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

public class CodeGenerator {
    private static int counter = 1;

    public static synchronized String generateCode() {
        String code = "A" + String.format("%03d", counter);
        counter++;
        return code;
    }
}

