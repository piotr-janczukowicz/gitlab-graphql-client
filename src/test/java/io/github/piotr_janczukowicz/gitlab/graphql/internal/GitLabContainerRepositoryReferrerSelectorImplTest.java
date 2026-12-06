package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryTagPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerRepositoryReferrerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"artifactType\":\"x\"" + "," + "\"digest\":\"x\"" + ","
            + "\"userPermissions\":{\"destroyContainerRepositoryTag\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabContainerRepositoryReferrerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactType());
        values.add(selector.digest());
        values.add(selector.userPermissions(
                GitLabContainerRepositoryTagPermissionsSelector::destroyContainerRepositoryTag));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerRepositoryReferrerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerRepositoryReferrerSelectorImpl::new,
                GitLabContainerRepositoryReferrerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", true);
    }
}
