package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenGranularScopeAccess;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenGranularScopeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPersonalAccessTokenSelectorImplTest {

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"description\":\"x\"" + "," + "\"expiresAt\":\"2024-05-01\"" + "," + "\"granular\":true" + ","
            + "\"id\":\"x\"" + "," + "\"lastUsedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"lastUsedIps\":[\"x\"]" + ","
            + "\"name\":\"x\"" + "," + "\"revoked\":true" + ","
            + "\"scopes\":[{\"__typename\": \"AccessTokenGranularScope\", \"access\": \"PERSONAL_PROJECTS\"}]" + ","
            + "\"sudo\":true" + "}";

    private static List<Object> readWithArguments(final GitLabPersonalAccessTokenSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.expiresAt());
        values.add(selector.granular());
        values.add(selector.id());
        values.add(selector.lastUsedAt());
        values.add(selector.lastUsedIps());
        values.add(selector.name());
        values.add(selector.revoked());
        values.add(selector.scopes(child -> child.on(
                GitLabAccessTokenGranularScopeSelector.class, GitLabAccessTokenGranularScopeSelector::access)));
        values.add(selector.sudo());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPersonalAccessTokenSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPersonalAccessTokenSelectorImpl::new,
                GitLabPersonalAccessTokenSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        LocalDate.of(2024, 5, 1),
                        true,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        List.of("x"),
                        "x",
                        true,
                        List.of(GitLabAccessTokenGranularScopeAccess.PERSONAL_PROJECTS),
                        true);
    }
}
