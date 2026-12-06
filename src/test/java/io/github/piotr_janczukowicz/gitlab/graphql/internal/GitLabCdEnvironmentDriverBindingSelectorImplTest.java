package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdEnvironmentDriverBindingSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"driverConfig\":\"text\"" + ","
                    + "\"driverRef\":\"x\"" + "," + "\"environment\":{\"applicationsCount\": 1}" + "," + "\"id\":\"x\""
                    + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"version\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCdEnvironmentDriverBindingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.driverConfig());
        values.add(selector.driverRef());
        values.add(selector.environment(GitLabCdEnvironmentSelector::applicationsCount));
        values.add(selector.id());
        values.add(selector.updatedAt());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdEnvironmentDriverBindingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCdEnvironmentDriverBindingSelectorImpl::new,
                GitLabCdEnvironmentDriverBindingSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabJson.of("text"),
                        "x",
                        1,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1);
    }
}
