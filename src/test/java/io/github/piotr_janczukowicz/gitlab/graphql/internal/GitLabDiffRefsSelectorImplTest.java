package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDiffRefsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"baseSha\":\"x\"" + "," + "\"headSha\":\"x\"" + "," + "\"startSha\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDiffRefsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.baseSha());
        values.add(selector.headSha());
        values.add(selector.startSha());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDiffRefsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDiffRefsSelectorImpl::new, GitLabDiffRefsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
