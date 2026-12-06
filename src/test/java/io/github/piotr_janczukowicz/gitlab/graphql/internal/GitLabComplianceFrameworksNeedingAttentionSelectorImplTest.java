package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceFrameworksNeedingAttentionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"framework\":{\"color\": \"x\"}" + "," + "\"id\":\"x\"" + ","
            + "\"projectsCount\":1" + "," + "\"requirementsCount\":1" + ","
            + "\"requirementsWithoutControls\":[{\"description\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(
            final GitLabComplianceFrameworksNeedingAttentionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.framework(GitLabComplianceFrameworkSelector::color));
        values.add(selector.id());
        values.add(selector.projectsCount());
        values.add(selector.requirementsCount());
        values.add(selector.requirementsWithoutControls(GitLabComplianceRequirementSelector::description));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabComplianceFrameworksNeedingAttentionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabComplianceFrameworksNeedingAttentionSelectorImpl::new,
                GitLabComplianceFrameworksNeedingAttentionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", 1, 1, List.of("x"));
    }
}
