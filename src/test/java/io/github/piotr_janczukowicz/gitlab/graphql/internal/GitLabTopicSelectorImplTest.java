package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTopicSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"avatarUrl\":\"x\"" + "," + "\"description\":\"x\"" + "," + "\"descriptionHtml\":\"x\"" + ","
                    + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"title\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabTopicSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl());
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.title());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTopicSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabTopicSelectorImpl::new, GitLabTopicSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x");
    }
}
