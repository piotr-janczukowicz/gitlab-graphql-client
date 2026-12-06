package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestExternalIssueSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"reference\":\"x\"" + "," + "\"title\":\"x\"" + "," + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestExternalIssueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.reference());
        values.add(selector.title());
        values.add(selector.webUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestExternalIssueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestExternalIssueSelectorImpl::new,
                GitLabMergeRequestExternalIssueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
