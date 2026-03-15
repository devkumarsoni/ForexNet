package com.forexnet.settlementservice.entities;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
public class Settle {

    private boolean settled;
}
