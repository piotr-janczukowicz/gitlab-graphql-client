package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminDuoAvailabilityLockedAncestorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoAvailability;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAdminDuoAvailabilityNamespaceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adminLocked\":true" + "," + "\"duoAvailability\":\"ALWAYS_ON\""
            + "," + "\"fullPath\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"inheritedValue\":\"ALWAYS_ON\"" + ","
            + "\"lockedByAncestor\":{\"fullPath\": \"x\"}" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAdminDuoAvailabilityNamespaceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminLocked());
        values.add(selector.duoAvailability());
        values.add(selector.fullPath());
        values.add(selector.id());
        values.add(selector.inheritedValue());
        values.add(selector.lockedByAncestor(GitLabAdminDuoAvailabilityLockedAncestorSelector::fullPath));
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAdminDuoAvailabilityNamespaceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAdminDuoAvailabilityNamespaceSelectorImpl::new,
                GitLabAdminDuoAvailabilityNamespaceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true, GitLabDuoAvailability.ALWAYS_ON, "x", "x", GitLabDuoAvailability.ALWAYS_ON, "x", "x");
    }
}
