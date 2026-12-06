package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPathLockPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPathLockSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + "," + "\"path\":\"x\"" + ","
                    + "\"user\":{\"active\": true}" + "," + "\"userPermissions\":{\"deletePathLock\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabPathLockSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.path());
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.userPermissions(GitLabPathLockPermissionsSelector::deletePathLock));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPathLockSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabPathLockSelectorImpl::new, GitLabPathLockSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), "x", "x", true, true);
    }
}
