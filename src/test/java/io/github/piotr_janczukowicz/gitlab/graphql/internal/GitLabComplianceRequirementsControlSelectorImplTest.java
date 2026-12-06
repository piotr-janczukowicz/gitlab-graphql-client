package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceRequirementsControlSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"complianceRequirement\":{\"description\": \"x\"}" + "," + "\"controlType\":\"x\"" + ","
                    + "\"expression\":\"x\"" + "," + "\"externalControlName\":\"x\"" + "," + "\"externalUrl\":\"x\""
                    + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"pingEnabled\":true" + "}";

    private static List<Object> readWithArguments(final GitLabComplianceRequirementsControlSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.complianceRequirement(GitLabComplianceRequirementSelector::description));
        values.add(selector.controlType());
        values.add(selector.expression());
        values.add(selector.externalControlName());
        values.add(selector.externalUrl());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.pingEnabled());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabComplianceRequirementsControlSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabComplianceRequirementsControlSelectorImpl::new,
                GitLabComplianceRequirementsControlSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", "x", true);
    }
}
