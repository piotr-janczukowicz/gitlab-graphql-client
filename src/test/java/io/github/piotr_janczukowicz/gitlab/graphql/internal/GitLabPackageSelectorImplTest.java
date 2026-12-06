package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComposerMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageLinksSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageTagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackageSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"_links\":{\"webPath\": \"x\"}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"id\":\"x\"" + "," + "\"metadata\":{\"__typename\": \"ComposerMetadata\", \"targetSha\": \"x\"}"
                    + "," + "\"name\":\"x\"" + "," + "\"packageType\":\"MAVEN\"" + ","
                    + "\"pipelines\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"protectionRuleExists\":true"
                    + "," + "\"status\":\"DEFAULT\"" + "," + "\"statusMessage\":\"x\"" + ","
                    + "\"tags\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"userPermissions\":{\"destroyPackage\": true}" + "," + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPackageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.links(GitLabPackageLinksSelector::webPath));
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.metadata(
                child -> child.on(GitLabComposerMetadataSelector.class, GitLabComposerMetadataSelector::targetSha)));
        values.add(selector.name());
        values.add(selector.packageType());
        values.add(selector.pipelines(Paging.first(1), GitLabPipelineSelector::active));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.protectionRuleExists());
        values.add(selector.status());
        values.add(selector.statusMessage());
        values.add(selector.tags(Paging.first(1), GitLabPackageTagSelector::createdAt));
        values.add(selector.updatedAt());
        values.add(selector.userPermissions(GitLabPackagePermissionsSelector::destroyPackage));
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabPackageSelectorImpl::new, GitLabPackageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        GitLabPackageTypeEnum.MAVEN,
                        new Connection<>(List.of(true), false, null),
                        1.5,
                        true,
                        GitLabPackageStatus.DEFAULT,
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x");
    }
}
