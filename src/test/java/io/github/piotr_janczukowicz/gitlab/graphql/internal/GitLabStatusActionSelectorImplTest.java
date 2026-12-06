package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabStatusActionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"buttonTitle\":\"x\"" + "," + "\"confirmationMessage\":\"x\"" + ","
            + "\"icon\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"method\":\"x\"" + "," + "\"path\":\"x\"" + ","
            + "\"title\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabStatusActionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.buttonTitle());
        values.add(selector.confirmationMessage());
        values.add(selector.icon());
        values.add(selector.id());
        values.add(selector.method());
        values.add(selector.path());
        values.add(selector.title());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabStatusActionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabStatusActionSelectorImpl::new, GitLabStatusActionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", "x");
    }
}
