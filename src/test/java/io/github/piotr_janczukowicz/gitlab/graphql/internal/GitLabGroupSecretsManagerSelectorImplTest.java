package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsManagerPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsManagerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupSecretsManagerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"readOnly\":true"
            + "," + "\"status\":\"PROVISIONING\"" + "," + "\"userPermissions\":{\"createSecrets\": true}" + ","
            + "\"writeDenialReason\":\"INELIGIBLE\"" + "}";

    private static List<Object> readWithArguments(final GitLabGroupSecretsManagerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.readOnly());
        values.add(selector.status());
        values.add(selector.userPermissions(GitLabGroupSecretsManagerPermissionsSelector::createSecrets));
        values.add(selector.writeDenialReason());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupSecretsManagerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGroupSecretsManagerSelectorImpl::new,
                GitLabGroupSecretsManagerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        true,
                        GitLabGroupSecretsManagerStatus.PROVISIONING,
                        true,
                        GitLabSecretsManagerWriteDenialReason.INELIGIBLE);
    }
}
