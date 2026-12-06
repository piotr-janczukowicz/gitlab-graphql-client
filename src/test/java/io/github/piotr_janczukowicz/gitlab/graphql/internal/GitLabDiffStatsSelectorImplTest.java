package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDiffStatsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"additions\":1" + "," + "\"deletions\":1" + "," + "\"path\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDiffStatsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.additions());
        values.add(selector.deletions());
        values.add(selector.path());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDiffStatsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDiffStatsSelectorImpl::new, GitLabDiffStatsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, "x");
    }
}
