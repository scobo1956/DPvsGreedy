package com.mycompany.dpvsgreedy;

import java.util.List;

public interface JustificationStrategy {

    List<String> justify(List<String> words, int maxWidth);
}
