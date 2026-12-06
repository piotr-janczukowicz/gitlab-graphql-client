package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerCloudProvisioningStepSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiRunnerGoogleCloudProvisioningSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"projectSetupShellScript\":\"x\"" + "," + "\"provisioningSteps\":[{\"instructions\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabCiRunnerGoogleCloudProvisioningSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.projectSetupShellScript());
        values.add(selector.provisioningSteps(
                "x",
                "x",
                "x",
                GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterBuilder.builder()
                        .runnerToken("x")
                        .build(),
                GitLabCiRunnerCloudProvisioningStepSelector::instructions));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabCiRunnerGoogleCloudProvisioningSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(
                selector.provisioningSteps("x", "x", "x", GitLabCiRunnerCloudProvisioningStepSelector::instructions));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiRunnerGoogleCloudProvisioningSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiRunnerGoogleCloudProvisioningSelectorImpl::new,
                GitLabCiRunnerGoogleCloudProvisioningSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabCiRunnerGoogleCloudProvisioningSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiRunnerGoogleCloudProvisioningSelectorImpl::new,
                GitLabCiRunnerGoogleCloudProvisioningSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of("x"));
    }
}
