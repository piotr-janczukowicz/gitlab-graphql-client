package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceViolationReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceViolationSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceViolationSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"id\":\"x\"" + "," + "\"mergeRequest\":{\"allowCollaboration\": true}" + ","
                    + "\"reason\":\"APPROVED_BY_MERGE_REQUEST_AUTHOR\"" + "," + "\"severityLevel\":\"INFO\"" + ","
                    + "\"violatingUser\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabComplianceViolationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.mergeRequest(GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.reason());
        values.add(selector.severityLevel());
        values.add(selector.violatingUser(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabComplianceViolationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabComplianceViolationSelectorImpl::new,
                GitLabComplianceViolationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        true,
                        GitLabComplianceViolationReason.APPROVED_BY_MERGE_REQUEST_AUTHOR,
                        GitLabComplianceViolationSeverity.INFO,
                        true);
    }
}
