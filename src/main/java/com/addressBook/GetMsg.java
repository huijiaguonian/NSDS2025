package com.addressBook;

import java.io.Serializable;

public class GetMsg implements Serializable {
    public final String name;

    public GetMsg(String name) {
        this.name = name;
    }
}

