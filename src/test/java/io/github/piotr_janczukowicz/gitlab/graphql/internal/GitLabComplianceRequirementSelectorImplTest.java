package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementsControlSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceRequirementSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"complianceRequirementsControls\":{\"nodes\": [{\"controlType\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"description\":\"x\"" + "," + "\"framework\":{\"color\": \"x\"}" + "," + "\"id\":\"x\"" + ","
            + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabComplianceRequirementSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.complianceRequirementsControls(
                Paging.first(1), GitLabComplianceRequirementsControlSelector::controlType));
        values.add(selector.description());
        values.add(selector.framework(GitLabComplianceFrameworkSelector::color));
        values.add(selector.id());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabComplianceRequirementSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabComplianceRequirementSelectorImpl::new,
                GitLabComplianceRequirementSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null), "x", "x", "x", "x");
    }
}
