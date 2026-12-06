package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeabilityCheckIdentifier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeabilityCheckStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestMergeabilityCheckSelectorImplTest {

    private static final String RESPONSE = "{" + "\"identifier\":\"NOT_OPEN\"" + "," + "\"status\":\"SUCCESS\"" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestMergeabilityCheckSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.identifier());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestMergeabilityCheckSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestMergeabilityCheckSelectorImpl::new,
                GitLabMergeRequestMergeabilityCheckSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(GitLabMergeabilityCheckIdentifier.NOT_OPEN, GitLabMergeabilityCheckStatus.SUCCESS);
    }
}
