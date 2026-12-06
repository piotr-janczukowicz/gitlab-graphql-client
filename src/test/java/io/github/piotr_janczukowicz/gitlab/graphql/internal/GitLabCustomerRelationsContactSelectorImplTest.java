package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomerRelationsOrganizationSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomerRelationsContactSelectorImplTest {

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"description\":\"x\"" + "," + "\"email\":\"x\"" + "," + "\"firstName\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"lastName\":\"x\"" + "," + "\"organization\":{\"active\": true}" + ","
            + "\"phone\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabCustomerRelationsContactSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.email());
        values.add(selector.firstName());
        values.add(selector.id());
        values.add(selector.lastName());
        values.add(selector.organization(GitLabCustomerRelationsOrganizationSelector::active));
        values.add(selector.phone());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomerRelationsContactSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCustomerRelationsContactSelectorImpl::new,
                GitLabCustomerRelationsContactSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
