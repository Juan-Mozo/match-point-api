package com.juanimozo.match_point_api.mappers;

public interface Mapper<A, B> {

    B mapTo(A a);

    A mapFrom(B b);
    
}
