package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationRunSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretsManagerPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretsManagerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSecretsManagerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"ciVariablesSecretsMigration\":{\"branchOptions\": [\"x\"]}" + ","
            + "\"ciVariablesSecretsMigrationRun\":{\"createdCount\": 1}" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"readOnly\":true" + ","
            + "\"status\":\"PROVISIONING\"" + "," + "\"userPermissions\":{\"createSecrets\": true}" + ","
            + "\"writeDenialReason\":\"INELIGIBLE\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectSecretsManagerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ciVariablesSecretsMigration(GitLabCiVariablesSecretsMigrationSelector::branchOptions));
        values.add(selector.ciVariablesSecretsMigrationRun(GitLabCiVariablesSecretsMigrationRunSelector::createdCount));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.readOnly());
        values.add(selector.status());
        values.add(selector.userPermissions(GitLabProjectSecretsManagerPermissionsSelector::createSecrets));
        values.add(selector.writeDenialReason());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectSecretsManagerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectSecretsManagerSelectorImpl::new,
                GitLabProjectSecretsManagerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        1,
                        1.5,
                        true,
                        GitLabProjectSecretsManagerStatus.PROVISIONING,
                        true,
                        GitLabSecretsManagerWriteDenialReason.INELIGIBLE);
    }
}
