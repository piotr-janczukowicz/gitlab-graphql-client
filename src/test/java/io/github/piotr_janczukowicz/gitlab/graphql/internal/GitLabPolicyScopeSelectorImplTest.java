package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScopeMatchMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityAttributeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyScopeSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"complianceFrameworks\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"excludingApplicationAttributes\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"excludingArchivedProjects\":true" + ","
            + "\"excludingBusinessImpactAttributes\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"excludingBusinessUnitAttributes\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"excludingExposureAttributes\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"excludingGroups\":{\"nodes\": [{\"achievementsPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"excludingPersonalProjects\":true" + ","
            + "\"excludingProjects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"includingApplicationAttributes\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"includingBusinessImpactAttributes\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"includingBusinessUnitAttributes\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"includingExposureAttributes\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"includingGroups\":{\"nodes\": [{\"achievementsPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"includingProjects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"matchMode\":\"ALL\"" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyScopeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.complianceFrameworks(Paging.first(1), GitLabComplianceFrameworkSelector::color));
        values.add(selector.excludingApplicationAttributes(Paging.first(1), GitLabSecurityAttributeSelector::color));
        values.add(selector.excludingArchivedProjects());
        values.add(selector.excludingBusinessImpactAttributes(Paging.first(1), GitLabSecurityAttributeSelector::color));
        values.add(selector.excludingBusinessUnitAttributes(Paging.first(1), GitLabSecurityAttributeSelector::color));
        values.add(selector.excludingExposureAttributes(Paging.first(1), GitLabSecurityAttributeSelector::color));
        values.add(selector.excludingGroups(Paging.first(1), GitLabGroupSelector::achievementsPath));
        values.add(selector.excludingPersonalProjects());
        values.add(selector.excludingProjects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.includingApplicationAttributes(Paging.first(1), GitLabSecurityAttributeSelector::color));
        values.add(selector.includingBusinessImpactAttributes(Paging.first(1), GitLabSecurityAttributeSelector::color));
        values.add(selector.includingBusinessUnitAttributes(Paging.first(1), GitLabSecurityAttributeSelector::color));
        values.add(selector.includingExposureAttributes(Paging.first(1), GitLabSecurityAttributeSelector::color));
        values.add(selector.includingGroups(Paging.first(1), GitLabGroupSelector::achievementsPath));
        values.add(selector.includingProjects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.matchMode());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyScopeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabPolicyScopeSelectorImpl::new, GitLabPolicyScopeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        true,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        true,
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        GitLabPolicyScopeMatchMode.ALL);
    }
}
