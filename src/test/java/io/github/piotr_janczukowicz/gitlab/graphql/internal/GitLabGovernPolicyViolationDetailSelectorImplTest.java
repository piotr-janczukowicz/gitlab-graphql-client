package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGovernPolicyViolationDetailSelectorImplTest {

    private static final String RESPONSE = "{" + "\"expected\":\"text\"" + "," + "\"path\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabGovernPolicyViolationDetailSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.expected());
        values.add(selector.path());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGovernPolicyViolationDetailSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGovernPolicyViolationDetailSelectorImpl::new,
                GitLabGovernPolicyViolationDetailSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabJson.of("text"), "x");
    }
}
