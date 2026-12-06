package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceComponentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceSemverSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiCatalogResourceVersionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"author\":{\"active\": true}" + "," + "\"commit\":{\"authorEmail\": \"x\"}" + ","
                    + "\"components\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\""
                    + "," + "\"path\":\"x\"" + "," + "\"readme\":\"x\"" + "," + "\"readmeHtml\":\"x\"" + ","
                    + "\"releasedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"semver\":{\"major\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabCiCatalogResourceVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.commit(GitLabCommitSelector::authorEmail));
        values.add(selector.components(Paging.first(1), GitLabCiCatalogResourceComponentSelector::description));
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.readme());
        values.add(selector.readmeHtml());
        values.add(selector.releasedAt());
        values.add(selector.semver(GitLabCiCatalogResourceSemverSelector::major));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiCatalogResourceVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiCatalogResourceVersionSelectorImpl::new,
                GitLabCiCatalogResourceVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1);
    }
}
