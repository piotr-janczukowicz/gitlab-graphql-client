package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabConanFileMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabConanMetadatumFileTypeEnum;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackageFileMetadataSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"conanFileType\":\"RECIPE_FILE\"" + "," + "\"__typename\":\"ConanFileMetadata\"" + "}";

    private static List<Object> readWithArguments(final GitLabPackageFileMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.updatedAt());
        values.add(selector.on(GitLabConanFileMetadataSelector.class, GitLabConanFileMetadataSelector::conanFileType));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackageFileMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPackageFileMetadataSelectorImpl::new,
                GitLabPackageFileMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabConanMetadatumFileTypeEnum.RECIPE_FILE);
    }
}
