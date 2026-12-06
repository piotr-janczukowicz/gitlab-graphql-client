package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyAnyMergeRequestViolationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"commits\":\"text\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyAnyMergeRequestViolationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commits());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyAnyMergeRequestViolationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPolicyAnyMergeRequestViolationSelectorImpl::new,
                GitLabPolicyAnyMergeRequestViolationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabJson.of("text"), "x");
    }
}
