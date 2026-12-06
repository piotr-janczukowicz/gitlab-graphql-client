package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabConanMetadatumFileTypeEnum;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabConanFileMetadataSelectorImplTest {

    private static final String RESPONSE = "{" + "\"conanFileType\":\"RECIPE_FILE\"" + ","
            + "\"conanPackageReference\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\""
            + "," + "\"packageRevision\":\"x\"" + "," + "\"recipeRevision\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabConanFileMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.conanFileType());
        values.add(selector.conanPackageReference());
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.packageRevision());
        values.add(selector.recipeRevision());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabConanFileMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabConanFileMetadataSelectorImpl::new,
                GitLabConanFileMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabConanMetadatumFileTypeEnum.RECIPE_FILE,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
