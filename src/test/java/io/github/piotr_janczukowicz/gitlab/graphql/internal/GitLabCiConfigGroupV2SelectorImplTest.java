package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigJobV2Selector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiConfigGroupV2SelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"jobs\":[{\"afterScript\": [\"x\"]}]" + "," + "\"name\":\"x\"" + "," + "\"size\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCiConfigGroupV2SelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.jobs(GitLabCiConfigJobV2Selector::afterScript));
        values.add(selector.name());
        values.add(selector.size());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiConfigGroupV2SelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiConfigGroupV2SelectorImpl::new,
                GitLabCiConfigGroupV2SelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(List.of("x")), "x", 1);
    }
}
