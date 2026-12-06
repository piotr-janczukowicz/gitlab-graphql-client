package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerGkeProvisioningSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiRunnerCloudProvisioningSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"projectSetupShellScript\":\"x\"" + "," + "\"__typename\":\"CiRunnerGkeProvisioning\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiRunnerCloudProvisioningSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitLabCiRunnerGkeProvisioningSelector.class,
                GitLabCiRunnerGkeProvisioningSelector::projectSetupShellScript));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiRunnerCloudProvisioningSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiRunnerCloudProvisioningSelectorImpl::new,
                GitLabCiRunnerCloudProvisioningSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
