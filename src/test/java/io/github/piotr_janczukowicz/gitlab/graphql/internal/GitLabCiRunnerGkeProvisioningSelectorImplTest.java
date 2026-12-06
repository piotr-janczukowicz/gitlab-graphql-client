package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerGkeProvisioningProvisioningStepsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerGkeProvisioningStepSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudNodePoolBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiRunnerGkeProvisioningSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"projectSetupShellScript\":\"x\"" + "," + "\"provisioningSteps\":[{\"instructions\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabCiRunnerGkeProvisioningSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.projectSetupShellScript());
        values.add(selector.provisioningSteps(
                "x",
                "x",
                "x",
                GitLabCiRunnerGkeProvisioningProvisioningStepsFilterBuilder.builder()
                        .nodePools(List.of(GitLabGoogleCloudNodePoolBuilder.builder()
                                .imageType("x")
                                .machineType("x")
                                .name("x")
                                .nodeCount(1)
                                .build()))
                        .build(),
                GitLabCiRunnerGkeProvisioningStepSelector::instructions));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabCiRunnerGkeProvisioningSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.provisioningSteps("x", "x", "x", GitLabCiRunnerGkeProvisioningStepSelector::instructions));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiRunnerGkeProvisioningSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiRunnerGkeProvisioningSelectorImpl::new,
                GitLabCiRunnerGkeProvisioningSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabCiRunnerGkeProvisioningSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiRunnerGkeProvisioningSelectorImpl::new,
                GitLabCiRunnerGkeProvisioningSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of("x"));
    }
}
