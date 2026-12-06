package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomerRelationsOrganizationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"defaultRate\":1.5" + "," + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"name\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabCustomerRelationsOrganizationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.createdAt());
        values.add(selector.defaultRate());
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomerRelationsOrganizationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCustomerRelationsOrganizationSelectorImpl::new,
                GitLabCustomerRelationsOrganizationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1.5,
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
