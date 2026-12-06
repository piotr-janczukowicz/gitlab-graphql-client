package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupSecretsManagerPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createSecrets\":true" + "," + "\"deleteSecrets\":true" + ","
            + "\"readMetadata\":true" + "," + "\"updateSecrets\":true" + "}";

    private static List<Object> readWithArguments(final GitLabGroupSecretsManagerPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createSecrets());
        values.add(selector.deleteSecrets());
        values.add(selector.readMetadata());
        values.add(selector.updateSecrets());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupSecretsManagerPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGroupSecretsManagerPermissionsSelectorImpl::new,
                GitLabGroupSecretsManagerPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true);
    }
}
