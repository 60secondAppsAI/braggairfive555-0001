<template> 


    <div>
        <div class="row card-container">
            <div class="col tax-card" v-for="tax in taxs" :key="tax.taxId">
                <div class="tax-info">
                
                         <div class="tax-image">
                            <img :src="require('@/assets/a01.png')" alt="Tax image" class="tax-img" />
                        </div>

        		<div class="tax-name"><a :href="'#tax/' +  tax.taxId"  target="_blank" class="tax-link">{{ tax.taxPercentage }}</a></div>
		  	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        taxs: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.tax-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.tax-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.tax-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.tax-info {
    margin-top: 0px;
}

.tax-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.tax-details p {
    margin-top: 0px;
    text-align: left;
}

.tax-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.tax-image {
	height: 200px;

}

.tax-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
