package com.example.filter_and_countitems.processor;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class OddNumberProcessor implements ItemProcessor<Integer,Integer> {
    @Override
    public Integer process(Integer item) throws Exception {
        if (item % 2 == 0){
            return null;
        }
        return item;
    }
}
