package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceComponentUsageDetailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceProjectUsageSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceVerificationLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceVersionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityLevelsEnum;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiCatalogResourceSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"archived\":true" + "," + "\"description\":\"x\"" + ","
            + "\"fullPath\":\"x\"" + "," + "\"icon\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"last30DayUsageCount\":1"
            + "," + "\"latestReleasedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"name\":\"x\"" + ","
            + "\"projectComponentUsages\":{\"nodes\": [{\"componentsUsed\": [{\"lastUsedDate\": \"2024-05-01\"}]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"starCount\":1" + "," + "\"starrersPath\":\"x\"" + "," + "\"topics\":[\"x\"]" + ","
            + "\"verificationLevel\":\"GITLAB_MAINTAINED\"" + ","
            + "\"versions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"visibilityLevel\":\"private\"" + "," + "\"webPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiCatalogResourceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.archived());
        values.add(selector.description());
        values.add(selector.fullPath());
        values.add(selector.icon());
        values.add(selector.id());
        values.add(selector.last30DayUsageCount());
        values.add(selector.latestReleasedAt());
        values.add(selector.name());
        values.add(selector.projectComponentUsages(
                Paging.first(1),
                GitLabCiCatalogResourceProjectComponentUsagesFilterBuilder.builder()
                        .versionId("x")
                        .versionIds(List.of("x"))
                        .componentName("x")
                        .sort(GitLabCiCatalogResourceProjectUsageSort.OLDEST_VERSION_ASC)
                        .build(),
                child -> child.componentsUsed(GitLabCiCatalogResourceComponentUsageDetailSelector::lastUsedDate)));
        values.add(selector.starCount());
        values.add(selector.starrersPath());
        values.add(selector.topics());
        values.add(selector.verificationLevel());
        values.add(selector.versions(
                Paging.first(1),
                GitLabCiCatalogResourceVersionsFilterBuilder.builder()
                        .name("x")
                        .search("x")
                        .build(),
                GitLabCiCatalogResourceVersionSelector::createdAt));
        values.add(selector.visibilityLevel());
        values.add(selector.webPath());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabCiCatalogResourceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.projectComponentUsages(
                Paging.first(1),
                child -> child.componentsUsed(GitLabCiCatalogResourceComponentUsageDetailSelector::lastUsedDate)));
        values.add(selector.versions(Paging.first(1), GitLabCiCatalogResourceVersionSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiCatalogResourceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiCatalogResourceSelectorImpl::new,
                GitLabCiCatalogResourceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        new Connection<>(List.of(List.of(LocalDate.of(2024, 5, 1))), false, null),
                        1,
                        "x",
                        List.of("x"),
                        GitLabCiCatalogResourceVerificationLevel.GITLAB_MAINTAINED,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        GitLabVisibilityLevelsEnum.PRIVATE,
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabCiCatalogResourceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiCatalogResourceSelectorImpl::new,
                GitLabCiCatalogResourceSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(List.of(LocalDate.of(2024, 5, 1))), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
