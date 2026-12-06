package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectComplianceRequirementStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"complianceFramework\":{\"color\": \"x\"}" + ","
            + "\"complianceRequirement\":{\"description\": \"x\"}" + "," + "\"failCount\":1" + "," + "\"id\":\"x\""
            + "," + "\"notApplicableCount\":1" + "," + "\"passCount\":1" + "," + "\"pendingCount\":1" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectComplianceRequirementStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.complianceFramework(GitLabComplianceFrameworkSelector::color));
        values.add(selector.complianceRequirement(GitLabComplianceRequirementSelector::description));
        values.add(selector.failCount());
        values.add(selector.id());
        values.add(selector.notApplicableCount());
        values.add(selector.passCount());
        values.add(selector.pendingCount());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectComplianceRequirementStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectComplianceRequirementStatusSelectorImpl::new,
                GitLabProjectComplianceRequirementStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", 1, "x", 1, 1, 1, 1.5, Instant.parse("2024-05-01T10:15:30Z"));
    }
}
