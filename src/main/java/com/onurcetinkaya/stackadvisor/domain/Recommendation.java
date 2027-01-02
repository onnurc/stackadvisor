package com.onurcetinkaya.stackadvisor.domain;

import java.util.List;

public record Recommendation(String summary,
                             List<String> assumptions,
                             List<StackComponent> components,
                             List<String> risks,
                             List<String> notNeeded) {
}
